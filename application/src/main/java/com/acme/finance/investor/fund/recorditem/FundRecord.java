package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.text.Text;

/** A fund record. Its code is unique within a tenant. */
public final class FundRecord {
    private final String code;
    private final String title;
    private final double margin;
    private final double budget;
    private final double rate;
    private final String name;
    private final double score;
    private final int sequence;
    private final int attempts;
    private final String ledgerCode;
    private FundRecordStatus status;

    public FundRecord(
            String code,
            String title,
            double margin,
            double budget,
            double rate,
            String name,
            double score,
            int sequence,
            int attempts,
            String ledgerCode,
            FundRecordStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.budget = budget;
        this.rate = rate;
        this.name = name;
        this.score = score;
        this.sequence = sequence;
        this.attempts = attempts;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public double getBudget() {
        return budget;
    }

    public double getRate() {
        return rate;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public int getSequence() {
        return sequence;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public FundRecordStatus getStatus() {
        return status;
    }

    public void setStatus(FundRecordStatus status) {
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

    public boolean canMoveTo(FundRecordStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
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
                return next == FundRecordStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FundRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netValue() {
        return Math.round(((double) sequence + budget) * 100.0) / 100.0;
    }

    public FundRecord copy() {
        return new FundRecord(code, title, margin, budget, rate, name, score, sequence, attempts, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
