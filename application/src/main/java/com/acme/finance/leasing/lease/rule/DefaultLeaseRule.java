package com.acme.finance.leasing.lease.rule;

import com.acme.finance.kit.text.Text;

/** A default lease rule as the lease team keeps it. */
public final class DefaultLeaseRule {
    private final String code;
    private final String label;
    private int revision;
    private final String notes;
    private final double minimum;
    private final String timezone;
    private int updatedAt;
    private DefaultLeaseRuleStatus status;

    public DefaultLeaseRule(
            String code,
            String label,
            int revision,
            String notes,
            double minimum,
            String timezone,
            int updatedAt,
            DefaultLeaseRuleStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.notes = notes;
        this.minimum = minimum;
        this.timezone = timezone;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getNotes() {
        return notes;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public DefaultLeaseRuleStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultLeaseRuleStatus status) {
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

    public boolean canMoveTo(DefaultLeaseRuleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == DefaultLeaseRuleStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == DefaultLeaseRuleStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultLeaseRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default lease rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) revision + (double) updatedAt) * 100.0) / 100.0;
    }

    public DefaultLeaseRule copy() {
        return new DefaultLeaseRule(code, label, revision, notes, minimum, timezone, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
