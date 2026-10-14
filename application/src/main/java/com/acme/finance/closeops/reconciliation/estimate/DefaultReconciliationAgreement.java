package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.text.Text;

/** One default reconciliation agreement, with what the planners need to act on it. */
public final class DefaultReconciliationAgreement {
    private final String code;
    private final String label;
    private final double approvalLimit;
    private int expiresAt;
    private final String category;
    private final String locale;
    private final double fxRate;
    private final String title;
    private DefaultReconciliationAgreementStatus status;

    public DefaultReconciliationAgreement(
            String code,
            String label,
            double approvalLimit,
            int expiresAt,
            String category,
            String locale,
            double fxRate,
            String title,
            DefaultReconciliationAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.expiresAt = expiresAt;
        this.category = category;
        this.locale = locale;
        this.fxRate = fxRate;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCategory() {
        return category;
    }

    public String getLocale() {
        return locale;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getTitle() {
        return title;
    }

    public DefaultReconciliationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultReconciliationAgreementStatus status) {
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

    public boolean canMoveTo(DefaultReconciliationAgreementStatus next) {
        switch (status) {
            case NEW -> {
                return next == DefaultReconciliationAgreementStatus.QUEUED || next == DefaultReconciliationAgreementStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DefaultReconciliationAgreementStatus.DONE;
            }
            case DONE -> {
                return next == DefaultReconciliationAgreementStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DefaultReconciliationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default reconciliation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "default reconciliation agreement", code);
    }

    public double effectiveExposure() {
        return Math.round((approvalLimit - (double) expiresAt) * 100.0) / 100.0;
    }

    public DefaultReconciliationAgreement copy() {
        return new DefaultReconciliationAgreement(
                code,
                label,
                approvalLimit,
                expiresAt,
                category,
                locale,
                fxRate,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
