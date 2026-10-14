package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.text.Text;

/** One regional lease plan, with what the planners need to act on it. */
public final class RegionalLeasePlan {
    private final String code;
    private final String label;
    private final int valueDate;
    private final double rate;
    private int revision;
    private int expiresAt;
    private final int endsAt;
    private final double maximum;
    private RegionalLeasePlanStatus status;

    public RegionalLeasePlan(
            String code,
            String label,
            int valueDate,
            double rate,
            int revision,
            int expiresAt,
            int endsAt,
            double maximum,
            RegionalLeasePlanStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.rate = rate;
        this.revision = revision;
        this.expiresAt = expiresAt;
        this.endsAt = endsAt;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getRate() {
        return rate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public RegionalLeasePlanStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalLeasePlanStatus status) {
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

    public boolean canMoveTo(RegionalLeasePlanStatus next) {
        switch (status) {
            case NEW -> {
                return next == RegionalLeasePlanStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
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

    public void moveTo(RegionalLeasePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional lease plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedValue() {
        return Math.round(((double) valueDate - (double) expiresAt) * 100.0) / 100.0;
    }

    public RegionalLeasePlan copy() {
        return new RegionalLeasePlan(code, label, valueDate, rate, revision, expiresAt, endsAt, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
