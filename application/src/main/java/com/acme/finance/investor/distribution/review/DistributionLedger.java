package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.text.Text;

/** The record of a distribution ledger and its current status. */
public final class DistributionLedger {
    private String code;
    private String label;
    private int retries;
    private final boolean archived;
    private String name;
    private final String channel;
    private final int durationMinutes;
    private final String notes;
    private final String entityCode;
    private DistributionLedgerStatus status;

    public DistributionLedger(
            String code,
            String label,
            int retries,
            boolean archived,
            String name,
            String channel,
            int durationMinutes,
            String notes,
            String entityCode,
            DistributionLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.archived = archived;
        this.name = name;
        this.channel = channel;
        this.durationMinutes = durationMinutes;
        this.notes = notes;
        this.entityCode = entityCode;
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

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChannel() {
        return channel;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNotes() {
        return notes;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public DistributionLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionLedgerStatus status) {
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

    public boolean canMoveTo(DistributionLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DistributionLedgerStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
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

    public void moveTo(DistributionLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "distribution ledger", code);
    }

    public double adjustedValue() {
        return Math.round((double) durationMinutes * (double) retries * 100.0) / 100.0;
    }

    public DistributionLedger copy() {
        return new DistributionLedger(
                code,
                label,
                retries,
                archived,
                name,
                channel,
                durationMinutes,
                notes,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
