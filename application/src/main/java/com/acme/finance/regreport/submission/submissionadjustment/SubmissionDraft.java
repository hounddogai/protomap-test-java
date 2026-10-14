package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.text.Text;

/** A submission draft as the submission team keeps it. */
public final class SubmissionDraft {
    private final String code;
    private final String title;
    private final double amount;
    private final double ratio;
    private final String counterparty;
    private final double principal;
    private SubmissionDraftStatus status;

    public SubmissionDraft(
            String code,
            String title,
            double amount,
            double ratio,
            String counterparty,
            double principal,
            SubmissionDraftStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.ratio = ratio;
        this.counterparty = counterparty;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getPrincipal() {
        return principal;
    }

    public SubmissionDraftStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionDraftStatus status) {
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

    public boolean canMoveTo(SubmissionDraftStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SubmissionDraftStatus.READY;
            }
            case WARMING -> {
                return next == SubmissionDraftStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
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

    public void moveTo(SubmissionDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedExposure() {
        return Math.round(amount * ratio * 100.0) / 100.0;
    }

    public SubmissionDraft copy() {
        return new SubmissionDraft(code, title, amount, ratio, counterparty, principal, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
