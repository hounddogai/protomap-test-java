package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.text.Text;

/** One approval chain draft, with what the planners need to act on it. */
public final class ApprovalChainDraft {
    private String code;
    private String title;
    private String contactEmail;
    private final double fxRate;
    private final int bookingDate;
    private final int attempts;
    private final int windowDays;
    private final String label;
    private final double taxRate;
    private ApprovalChainDraftStatus status;

    public ApprovalChainDraft(
            String code,
            String title,
            String contactEmail,
            double fxRate,
            int bookingDate,
            int attempts,
            int windowDays,
            String label,
            double taxRate,
            ApprovalChainDraftStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.fxRate = fxRate;
        this.bookingDate = bookingDate;
        this.attempts = attempts;
        this.windowDays = windowDays;
        this.label = label;
        this.taxRate = taxRate;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public ApprovalChainDraftStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainDraftStatus status) {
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

    public boolean canMoveTo(ApprovalChainDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ApprovalChainDraftStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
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

    public void moveTo(ApprovalChainDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "approval chain draft", code);
    }

    public double netLoad() {
        return Math.round((double) attempts * taxRate * 100.0) / 100.0;
    }

    public ApprovalChainDraft copy() {
        return new ApprovalChainDraft(
                code,
                title,
                contactEmail,
                fxRate,
                bookingDate,
                attempts,
                windowDays,
                label,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
