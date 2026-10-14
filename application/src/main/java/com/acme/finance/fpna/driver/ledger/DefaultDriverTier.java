package com.acme.finance.fpna.driver.ledger;

import com.acme.finance.kit.text.Text;

/** A default driver tier. Its code is unique within a tenant. */
public final class DefaultDriverTier {
    private final String code;
    private String label;
    private final int windowDays;
    private String summary;
    private int revision;
    private int limit;
    private DefaultDriverTierStatus status;

    public DefaultDriverTier(
            String code,
            String label,
            int windowDays,
            String summary,
            int revision,
            int limit,
            DefaultDriverTierStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.summary = summary;
        this.revision = revision;
        this.limit = limit;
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

    public int getWindowDays() {
        return windowDays;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public DefaultDriverTierStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultDriverTierStatus status) {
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

    public boolean canMoveTo(DefaultDriverTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DefaultDriverTierStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == DefaultDriverTierStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DefaultDriverTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default driver tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "default driver tier", code);
    }

    public double effectiveValue() {
        return Math.round(((double) limit - (double) revision) * 100.0) / 100.0;
    }

    public DefaultDriverTier copy() {
        return new DefaultDriverTier(code, label, windowDays, summary, revision, limit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
