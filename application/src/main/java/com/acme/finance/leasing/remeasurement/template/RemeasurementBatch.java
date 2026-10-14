package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.text.Text;

/** A remeasurement batch as the remeasurement team keeps it. */
public final class RemeasurementBatch {
    private String code;
    private String name;
    private final double score;
    private final boolean visible;
    private final String label;
    private RemeasurementBatchStatus status;

    public RemeasurementBatch(
            String code,
            String name,
            double score,
            boolean visible,
            String label,
            RemeasurementBatchStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.visible = visible;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLabel() {
        return label;
    }

    public RemeasurementBatchStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementBatchStatus next) {
        switch (status) {
            case NEW -> {
                return next == RemeasurementBatchStatus.RUNNING || next == RemeasurementBatchStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "remeasurement batch", code);
    }

    public double measuredValue() {
        return score;
    }

    public RemeasurementBatch copy() {
        return new RemeasurementBatch(code, name, score, visible, label, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
