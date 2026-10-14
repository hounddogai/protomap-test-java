package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.text.Text;

/** The record of a lenient performance obligation ledger and its current status. */
public final class LenientPerformanceObligationLedger {
    private final String code;
    private String label;
    private double score;
    private int expiresAt;
    private String source;
    private double amount;
    private LenientPerformanceObligationLedgerStatus status;

    public LenientPerformanceObligationLedger(
            String code,
            String label,
            double score,
            int expiresAt,
            String source,
            double amount,
            LenientPerformanceObligationLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.expiresAt = expiresAt;
        this.source = source;
        this.amount = amount;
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

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LenientPerformanceObligationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(LenientPerformanceObligationLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientPerformanceObligationLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientPerformanceObligationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient performance obligation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedVolume() {
        return Math.round(score * amount * 100.0) / 100.0;
    }

    public LenientPerformanceObligationLedger copy() {
        return new LenientPerformanceObligationLedger(code, label, score, expiresAt, source, amount, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
