package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.kit.text.Text;

/** A journal estimate. Its code is unique within a tenant. */
public final class JournalEstimate {
    private String code;
    private final String name;
    private final boolean archived;
    private String entityCode;
    private final double rate;
    private double threshold;
    private final boolean active;
    private JournalEstimateStatus status;

    public JournalEstimate(
            String code,
            String name,
            boolean archived,
            String entityCode,
            double rate,
            double threshold,
            boolean active,
            JournalEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.entityCode = entityCode;
        this.rate = rate;
        this.threshold = threshold;
        this.active = active;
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

    public boolean isArchived() {
        return archived;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getRate() {
        return rate;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public boolean isActive() {
        return active;
    }

    public JournalEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(JournalEstimateStatus status) {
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

    public boolean canMoveTo(JournalEstimateStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == JournalEstimateStatus.REJECTED || next == JournalEstimateStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(JournalEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netExposure() {
        return Math.round((rate + threshold) * 100.0) / 100.0;
    }

    public JournalEstimate copy() {
        return new JournalEstimate(code, name, archived, entityCode, rate, threshold, active, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
