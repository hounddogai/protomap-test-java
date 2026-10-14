package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.text.Text;

/** A renewal mapping as the renewal team keeps it. */
public final class RenewalMapping {
    private final String code;
    private final String label;
    private final String notes;
    private final String ledgerCode;
    private final String counterparty;
    private final String channel;
    private final double fxRate;
    private final String description;
    private final String checksum;
    private final double budget;
    private RenewalMappingStatus status;

    public RenewalMapping(
            String code,
            String label,
            String notes,
            String ledgerCode,
            String counterparty,
            String channel,
            double fxRate,
            String description,
            String checksum,
            double budget,
            RenewalMappingStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.ledgerCode = ledgerCode;
        this.counterparty = counterparty;
        this.channel = channel;
        this.fxRate = fxRate;
        this.description = description;
        this.checksum = checksum;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getNotes() {
        return notes;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getChannel() {
        return channel;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getDescription() {
        return description;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getBudget() {
        return budget;
    }

    public RenewalMappingStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalMappingStatus status) {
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

    public boolean canMoveTo(RenewalMappingStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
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

    public void moveTo(RenewalMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveVolume() {
        return Math.round((fxRate - budget) * 100.0) / 100.0;
    }

    public RenewalMapping copy() {
        return new RenewalMapping(
                code,
                label,
                notes,
                ledgerCode,
                counterparty,
                channel,
                fxRate,
                description,
                checksum,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
