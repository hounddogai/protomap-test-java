package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.text.Text;

/** A cash position policy as the cash position team keeps it. */
public final class CashPositionPolicy {
    private final String code;
    private final String name;
    private final String contactEmail;
    private final double approvalLimit;
    private final double rate;
    private final String locale;
    private final boolean archived;
    private final String glAccount;
    private CashPositionPolicyStatus status;

    public CashPositionPolicy(
            String code,
            String name,
            String contactEmail,
            double approvalLimit,
            double rate,
            String locale,
            boolean archived,
            String glAccount,
            CashPositionPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.approvalLimit = approvalLimit;
        this.rate = rate;
        this.locale = locale;
        this.archived = archived;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getRate() {
        return rate;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public CashPositionPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionPolicyStatus status) {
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

    public boolean canMoveTo(CashPositionPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CashPositionPolicyStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CashPositionPolicyStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round(approvalLimit * rate * 100.0) / 100.0;
    }

    public CashPositionPolicy copy() {
        return new CashPositionPolicy(
                code,
                name,
                contactEmail,
                approvalLimit,
                rate,
                locale,
                archived,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
