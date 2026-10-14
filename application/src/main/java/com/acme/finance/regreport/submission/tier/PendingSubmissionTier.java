package com.acme.finance.regreport.submission.tier;

import com.acme.finance.kit.text.Text;

/** A pending submission tier as the submission team keeps it. */
public final class PendingSubmissionTier {
    private final String code;
    private final String title;
    private final boolean approved;
    private final String locale;
    private final int sequence;
    private PendingSubmissionTierStatus status;

    public PendingSubmissionTier(
            String code,
            String title,
            boolean approved,
            String locale,
            int sequence,
            PendingSubmissionTierStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.locale = locale;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getLocale() {
        return locale;
    }

    public int getSequence() {
        return sequence;
    }

    public PendingSubmissionTierStatus getStatus() {
        return status;
    }

    public void setStatus(PendingSubmissionTierStatus status) {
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

    public boolean canMoveTo(PendingSubmissionTierStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PendingSubmissionTierStatus.DRAINING;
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

    public void moveTo(PendingSubmissionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending submission tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public PendingSubmissionTier copy() {
        return new PendingSubmissionTier(code, title, approved, locale, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
