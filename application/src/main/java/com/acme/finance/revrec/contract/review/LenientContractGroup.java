package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.text.Text;

/** A lenient contract group as the contract team keeps it. */
public final class LenientContractGroup {
    private final String code;
    private final String title;
    private final int attempts;
    private final boolean pinned;
    private final String currency;
    private final String ledgerCode;
    private final String source;
    private int endsAt;
    private LenientContractGroupStatus status;

    public LenientContractGroup(
            String code,
            String title,
            int attempts,
            boolean pinned,
            String currency,
            String ledgerCode,
            String source,
            int endsAt,
            LenientContractGroupStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.pinned = pinned;
        this.currency = currency;
        this.ledgerCode = ledgerCode;
        this.source = source;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getCurrency() {
        return currency;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getSource() {
        return source;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public LenientContractGroupStatus getStatus() {
        return status;
    }

    public void setStatus(LenientContractGroupStatus status) {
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

    public boolean canMoveTo(LenientContractGroupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == LenientContractGroupStatus.REOPENED || next == LenientContractGroupStatus.ARCHIVED;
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

    public void moveTo(LenientContractGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient contract group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedTotal() {
        return Math.round((double) endsAt * (double) attempts * 100.0) / 100.0;
    }

    public LenientContractGroup copy() {
        return new LenientContractGroup(code, title, attempts, pinned, currency, ledgerCode, source, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
