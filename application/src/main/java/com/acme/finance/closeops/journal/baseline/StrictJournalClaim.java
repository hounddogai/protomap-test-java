package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.text.Text;

/** A strict journal claim as the journal team keeps it. */
public final class StrictJournalClaim {
    private final String code;
    private String name;
    private final boolean approved;
    private final double ratio;
    private final String glAccount;
    private final int valueDate;
    private StrictJournalClaimStatus status;

    public StrictJournalClaim(
            String code,
            String name,
            boolean approved,
            double ratio,
            String glAccount,
            int valueDate,
            StrictJournalClaimStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.ratio = ratio;
        this.glAccount = glAccount;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getRatio() {
        return ratio;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getValueDate() {
        return valueDate;
    }

    public StrictJournalClaimStatus getStatus() {
        return status;
    }

    public void setStatus(StrictJournalClaimStatus status) {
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

    public boolean canMoveTo(StrictJournalClaimStatus next) {
        switch (status) {
            case OPEN -> {
                return next == StrictJournalClaimStatus.RESOLVED;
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
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == StrictJournalClaimStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StrictJournalClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict journal claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "strict journal claim", code);
    }

    public double adjustedVolume() {
        return Math.round((ratio - (double) valueDate) * 100.0) / 100.0;
    }

    public StrictJournalClaim copy() {
        return new StrictJournalClaim(code, name, approved, ratio, glAccount, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
