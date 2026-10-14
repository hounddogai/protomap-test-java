package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.text.Text;

/** One pending journal claim, with what the planners need to act on it. */
public final class PendingJournalClaim {
    private String code;
    private String title;
    private final String locale;
    private final double cost;
    private final String glAccount;
    private final String phone;
    private int endsAt;
    private final double minimum;
    private PendingJournalClaimStatus status;

    public PendingJournalClaim(
            String code,
            String title,
            String locale,
            double cost,
            String glAccount,
            String phone,
            int endsAt,
            double minimum,
            PendingJournalClaimStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.cost = cost;
        this.glAccount = glAccount;
        this.phone = phone;
        this.endsAt = endsAt;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocale() {
        return locale;
    }

    public double getCost() {
        return cost;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getPhone() {
        return phone;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public PendingJournalClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PendingJournalClaimStatus status) {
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

    public boolean canMoveTo(PendingJournalClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingJournalClaimStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == PendingJournalClaimStatus.REJECTED || next == PendingJournalClaimStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PendingJournalClaimStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingJournalClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending journal claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round(((double) endsAt + minimum) * 100.0) / 100.0;
    }

    public PendingJournalClaim copy() {
        return new PendingJournalClaim(code, title, locale, cost, glAccount, phone, endsAt, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
