package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.text.Text;

/** A seasonal elimination ledger. Its code is unique within a tenant. */
public final class SeasonalEliminationLedger {
    private String code;
    private String name;
    private final double rate;
    private final String summary;
    private final int sequence;
    private String checksum;
    private final String title;
    private SeasonalEliminationLedgerStatus status;

    public SeasonalEliminationLedger(
            String code,
            String name,
            double rate,
            String summary,
            int sequence,
            String checksum,
            String title,
            SeasonalEliminationLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.summary = summary;
        this.sequence = sequence;
        this.checksum = checksum;
        this.title = title;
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

    public double getRate() {
        return rate;
    }

    public String getSummary() {
        return summary;
    }

    public int getSequence() {
        return sequence;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getTitle() {
        return title;
    }

    public SeasonalEliminationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalEliminationLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalEliminationLedgerStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == SeasonalEliminationLedgerStatus.SUSPENDED || next == SeasonalEliminationLedgerStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalEliminationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal elimination ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal elimination ledger", code);
    }

    public double adjustedTotal() {
        return Math.round(((double) sequence - rate) * 100.0) / 100.0;
    }

    public SeasonalEliminationLedger copy() {
        return new SeasonalEliminationLedger(code, name, rate, summary, sequence, checksum, title, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
