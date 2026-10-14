package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.text.Text;

/** A regional allocation segment as the allocation team keeps it. */
public final class RegionalAllocationSegment {
    private final String code;
    private final String title;
    private final String name;
    private final String currency;
    private final String ledgerCode;
    private final String glAccount;
    private final double score;
    private RegionalAllocationSegmentStatus status;

    public RegionalAllocationSegment(
            String code,
            String title,
            String name,
            String currency,
            String ledgerCode,
            String glAccount,
            double score,
            RegionalAllocationSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.currency = currency;
        this.ledgerCode = ledgerCode;
        this.glAccount = glAccount;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public String getCurrency() {
        return currency;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getScore() {
        return score;
    }

    public RegionalAllocationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAllocationSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalAllocationSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalAllocationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional allocation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public RegionalAllocationSegment copy() {
        return new RegionalAllocationSegment(code, title, name, currency, ledgerCode, glAccount, score, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
