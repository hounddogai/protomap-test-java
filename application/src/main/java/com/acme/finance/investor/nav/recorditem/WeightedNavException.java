package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** A weighted nav exception as the nav team keeps it. */
public final class WeightedNavException {
    private final String code;
    private final String label;
    private final String locale;
    private final Map<String, String> attributes;
    private final double score;
    private final double threshold;
    private final List<String> tags;
    private WeightedNavExceptionStatus status;

    public WeightedNavException(
            String code,
            String label,
            String locale,
            Map<String, String> attributes,
            double score,
            double threshold,
            List<String> tags,
            WeightedNavExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.attributes = attributes;
        this.score = score;
        this.threshold = threshold;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getScore() {
        return score;
    }

    public double getThreshold() {
        return threshold;
    }

    public List<String> getTags() {
        return tags;
    }

    public WeightedNavExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedNavExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedNavExceptionStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == WeightedNavExceptionStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedNavExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted nav exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netTotal() {
        return Math.round(threshold * score * 100.0) / 100.0;
    }

    public WeightedNavException copy() {
        return new WeightedNavException(code, label, locale, attributes, score, threshold, tags, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
