package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.text.Text;

/** One manual standalone price milestone, with what the planners need to act on it. */
public final class ManualStandalonePriceMilestone {
    private final String code;
    private final String title;
    private int graceDays;
    private int bookingDate;
    private final String contactEmail;
    private final String glAccount;
    private final int priority;
    private final int attempts;
    private ManualStandalonePriceMilestoneStatus status;

    public ManualStandalonePriceMilestone(
            String code,
            String title,
            int graceDays,
            int bookingDate,
            String contactEmail,
            String glAccount,
            int priority,
            int attempts,
            ManualStandalonePriceMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.bookingDate = bookingDate;
        this.contactEmail = contactEmail;
        this.glAccount = glAccount;
        this.priority = priority;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getPriority() {
        return priority;
    }

    public int getAttempts() {
        return attempts;
    }

    public ManualStandalonePriceMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(ManualStandalonePriceMilestoneStatus status) {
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

    public boolean canMoveTo(ManualStandalonePriceMilestoneStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ManualStandalonePriceMilestoneStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == ManualStandalonePriceMilestoneStatus.COMPLETED || next == ManualStandalonePriceMilestoneStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ManualStandalonePriceMilestoneStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ManualStandalonePriceMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual standalone price milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual standalone price milestone", code);
    }

    public double netVolume() {
        return Math.round((double) graceDays * (double) attempts * 100.0) / 100.0;
    }

    public ManualStandalonePriceMilestone copy() {
        return new ManualStandalonePriceMilestone(
                code,
                title,
                graceDays,
                bookingDate,
                contactEmail,
                glAccount,
                priority,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
