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
package se.trixon.almond.swing;

import java.awt.Dimension;
import java.awt.Point;

/**
 *
 * @author Patrik Karlström <patrik@trixon.se>
 */
public class MathHelperSwing {

    //TODO This belongs to core.MathHelper
    public static Point indexToPoint(int index, Dimension d) {
        return new Point(index % d.width, index / d.width);
    }

    public static void main(String[] args) {
        System.out.println(pointToIndex(new Point(3, 1), new Dimension(5, 3)));
        System.out.println(indexToPoint(14, new Dimension(5, 3)));
    }

    //TODO This belongs to core.MathHelper
    public static int pointToIndex(Point p, Dimension d) {
        return p.y * d.width + p.x;
    }

}
