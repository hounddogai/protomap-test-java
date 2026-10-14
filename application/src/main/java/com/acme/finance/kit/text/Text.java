package com.acme.finance.kit.text;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public final class Text {
    private Text() {}

    /** Trims a value and lowers its case, so lookups ignore how people typed it. */
    public static String normalize(String s) {
        String trimmed = s.strip();
        if (trimmed.length() == 0) {
            return "";
        }
        return trimmed.toLowerCase(Locale.ROOT);
    }

    /** Turns a display name into a lowercase, dash-separated key. */
    public static String slugify(String s) {
        List<String> parts = List.of(s.strip().toLowerCase(Locale.ROOT).split(Pattern.quote(" "), -1));
        List<String> kept = new ArrayList<>();
        for (String part : parts) {
            if (part.length() > 0) {
                kept.add(part);
            }
        }
        return String.join("-", kept);
    }

    /** Shortens a value to at most limit characters, marking the cut with an ellipsis. */
    public static String truncate(String s, int limit) {
        if (s.length() <= limit) {
            return s;
        }
        if (limit <= 3) {
            return s.substring(0, limit);
        }
        return s.substring(0, limit - 3) + "...";
    }

    /** Masks all but the last keep characters, as receipts and logs show references. */
    public static String maskTail(String s, int keep) {
        if (s.length() <= keep) {
            return s;
        }
        int hidden = s.length() - keep;
        return "*".repeat(hidden) + s.substring(s.length() - keep);
    }

    public static int wordCount(String s) {
        int count = 0;
        for (String word : List.of(s.strip().split(Pattern.quote(" "), -1))) {
            if (word.length() > 0) {
                count++;
            }
        }
        return count;
    }

    /** Reports whether any of the words occurs in s, ignoring case. */
    public static boolean containsAny(String s, List<String> words) {
        String lowered = s.toLowerCase(Locale.ROOT);
        for (String word : words) {
            if (lowered.contains(word.toLowerCase(Locale.ROOT))) {
                return true;
            }
        }
        return false;
    }

    public static String joinNonEmpty(List<String> parts, String sep) {
        List<String> kept = new ArrayList<>();
        for (String part : parts) {
            String clean = part.strip();
            if (!"".equals(clean)) {
                kept.add(clean);
            }
        }
        return String.join(sep, kept);
    }

    public static String firstNonEmpty(List<String> parts) {
        for (String part : parts) {
            if (!"".equals(part.strip())) {
                return part;
            }
        }
        return "";
    }

    /** Pads or cuts a value to exactly width characters, for fixed-width output. */
    public static String fit(String s, int width) {
        if (s.length() > width) {
            return s.substring(0, width);
        }
        return s + " ".repeat(Math.max(0, width - s.length()));
    }
}
