package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.text.Text;

/** A submission agreement as the submission team keeps it. */
public final class SubmissionAgreement {
    private String code;
    private String title;
    private final double approvalLimit;
    private String externalRef;
    private final String locale;
    private SubmissionAgreementStatus status;

    public SubmissionAgreement(
            String code,
            String title,
            double approvalLimit,
            String externalRef,
            String locale,
            SubmissionAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.externalRef = externalRef;
        this.locale = locale;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getLocale() {
        return locale;
    }

    public SubmissionAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionAgreementStatus next) {
        switch (status) {
            case NEW -> {
                return next == SubmissionAgreementStatus.DONE;
            }
            case QUEUED -> {
                return next == SubmissionAgreementStatus.RUNNING || next == SubmissionAgreementStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == SubmissionAgreementStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "submission agreement", code);
    }

    public double measuredValue() {
        return approvalLimit;
    }

    public SubmissionAgreement copy() {
        return new SubmissionAgreement(code, title, approvalLimit, externalRef, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
