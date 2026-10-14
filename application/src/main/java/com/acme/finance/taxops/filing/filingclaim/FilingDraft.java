package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.kit.text.Text;

/** The record of a filing draft and its current status. */
public final class FilingDraft {
    private final String code;
    private final String label;
    private String locale;
    private int endsAt;
    private String summary;
    private final double approvalLimit;
    private final boolean visible;
    private FilingDraftStatus status;

    public FilingDraft(
            String code,
            String label,
            String locale,
            int endsAt,
            String summary,
            double approvalLimit,
            boolean visible,
            FilingDraftStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.endsAt = endsAt;
        this.summary = summary;
        this.approvalLimit = approvalLimit;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isVisible() {
        return visible;
    }

    public FilingDraftStatus getStatus() {
        return status;
    }

    public void setStatus(FilingDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FilingDraftStatus.PENDING || next == FilingDraftStatus.CLOSED;
            }
            case PENDING -> {
                return next == FilingDraftStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == FilingDraftStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == FilingDraftStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FilingDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedVolume() {
        return Math.round(approvalLimit * (double) endsAt * 100.0) / 100.0;
    }

    public FilingDraft copy() {
        return new FilingDraft(code, label, locale, endsAt, summary, approvalLimit, visible, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
