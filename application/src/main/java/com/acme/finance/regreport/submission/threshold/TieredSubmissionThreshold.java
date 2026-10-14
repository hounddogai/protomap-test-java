package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** A tiered submission threshold as the submission team keeps it. */
public final class TieredSubmissionThreshold {
    private final String code;
    private final String name;
    private final String unit;
    private final String region;
    private final Map<String, String> attributes;
    private final List<String> tags;
    private final String title;
    private final boolean active;
    private final String description;
    private final double maximum;
    private final int limit;
    private TieredSubmissionThresholdStatus status;

    public TieredSubmissionThreshold(
            String code,
            String name,
            String unit,
            String region,
            Map<String, String> attributes,
            List<String> tags,
            String title,
            boolean active,
            String description,
            double maximum,
            int limit,
            TieredSubmissionThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.region = region;
        this.attributes = attributes;
        this.tags = tags;
        this.title = title;
        this.active = active;
        this.description = description;
        this.maximum = maximum;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public String getRegion() {
        return region;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getTitle() {
        return title;
    }

    public boolean isActive() {
        return active;
    }

    public String getDescription() {
        return description;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getLimit() {
        return limit;
    }

    public TieredSubmissionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(TieredSubmissionThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredSubmissionThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TieredSubmissionThresholdStatus.IN_PROGRESS || next == TieredSubmissionThresholdStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == TieredSubmissionThresholdStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == TieredSubmissionThresholdStatus.COMPLETED || next == TieredSubmissionThresholdStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredSubmissionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered submission threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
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

    public double effectiveValue() {
        return Math.round((double) limit * maximum * 100.0) / 100.0;
    }

    public TieredSubmissionThreshold copy() {
        return new TieredSubmissionThreshold(
                code,
                name,
                unit,
                region,
                attributes,
                tags,
                title,
                active,
                description,
                maximum,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
