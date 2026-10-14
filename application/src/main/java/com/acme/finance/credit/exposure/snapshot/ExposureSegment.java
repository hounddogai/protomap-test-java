package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a exposure segment and its current status. */
public final class ExposureSegment {
    private final String code;
    private String label;
    private final double weight;
    private double minimum;
    private final List<String> tags;
    private ExposureSegmentStatus status;

    public ExposureSegment(
            String code,
            String label,
            double weight,
            double minimum,
            List<String> tags,
            ExposureSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.minimum = minimum;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getWeight() {
        return weight;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public List<String> getTags() {
        return tags;
    }

    public ExposureSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ExposureSegmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ExposureSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round((weight - minimum) * 100.0) / 100.0;
    }

    public ExposureSegment copy() {
        return new ExposureSegment(code, label, weight, minimum, tags, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
