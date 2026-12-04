/*
 * Copyright 2026 Patrik Karlström <patrik@trixon.se>.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package se.trixon.almond.nbp.fx;

import se.trixon.almond.nbp.NbHelper;
import se.trixon.almond.util.fx.FxHelper;
import se.trixon.almond.util.icons.material.fx.MaterialIcon;

/**
 *
 * @author Patrik Karlström <patrik@trixon.se>
 */
public final class NbHelperFx {

    private NbHelperFx() {
    }

    public static void initNightModeIfNeeded() {
        NbHelper.initNightModeIfNeeded();
        if (NbHelper.isNightMode()) {
            FxHelper.setDarkThemeEnabled(true);
            var color = FxHelper.getFillColorForDarkTheme();
            MaterialIcon.setDefaultColor(color);
        }
    }
}
