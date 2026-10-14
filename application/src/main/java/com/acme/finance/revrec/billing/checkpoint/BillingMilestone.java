package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.text.Text;

/** A billing milestone. Its code is unique within a tenant. */
public final class BillingMilestone {
    private final String code;
    private final String label;
    private final String segment;
    private int valueDate;
    private int version;
    private String entityCode;
    private final double threshold;
    private BillingMilestoneStatus status;

    public BillingMilestone(
            String code,
            String label,
            String segment,
            int valueDate,
            int version,
            String entityCode,
            double threshold,
            BillingMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.valueDate = valueDate;
        this.version = version;
        this.entityCode = entityCode;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getThreshold() {
        return threshold;
    }

    public BillingMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(BillingMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingMilestoneStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) version - (double) valueDate) * 100.0) / 100.0;
    }

    public BillingMilestone copy() {
        return new BillingMilestone(code, label, segment, valueDate, version, entityCode, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
