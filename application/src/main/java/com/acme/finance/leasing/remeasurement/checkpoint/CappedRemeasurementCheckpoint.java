package com.acme.finance.leasing.remeasurement.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One capped remeasurement checkpoint, with what the planners need to act on it. */
public final class CappedRemeasurementCheckpoint {
    private String code;
    private String label;
    private final List<String> tags;
    private double minimum;
    private final double margin;
    private CappedRemeasurementCheckpointStatus status;

    public CappedRemeasurementCheckpoint(
            String code,
            String label,
            List<String> tags,
            double minimum,
            double margin,
            CappedRemeasurementCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.minimum = minimum;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getMargin() {
        return margin;
    }

    public CappedRemeasurementCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CappedRemeasurementCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedRemeasurementCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedRemeasurementCheckpointStatus.IN_REVIEW || next == CappedRemeasurementCheckpointStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CappedRemeasurementCheckpointStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedRemeasurementCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped remeasurement checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveVolume() {
        return Math.round(margin * minimum * 100.0) / 100.0;
    }

    public CappedRemeasurementCheckpoint copy() {
        return new CappedRemeasurementCheckpoint(code, label, tags, minimum, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
