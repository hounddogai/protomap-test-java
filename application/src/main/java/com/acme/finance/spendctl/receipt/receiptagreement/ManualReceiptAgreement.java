package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.text.Text;

/** One manual receipt agreement, with what the planners need to act on it. */
public final class ManualReceiptAgreement {
    private String code;
    private String label;
    private String glAccount;
    private final boolean pinned;
    private final double budget;
    private String title;
    private final String locale;
    private final String unit;
    private final double interestRate;
    private ManualReceiptAgreementStatus status;

    public ManualReceiptAgreement(
            String code,
            String label,
            String glAccount,
            boolean pinned,
            double budget,
            String title,
            String locale,
            String unit,
            double interestRate,
            ManualReceiptAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.pinned = pinned;
        this.budget = budget;
        this.title = title;
        this.locale = locale;
        this.unit = unit;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getBudget() {
        return budget;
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

    public String getUnit() {
        return unit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public ManualReceiptAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ManualReceiptAgreementStatus status) {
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

    public boolean canMoveTo(ManualReceiptAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ManualReceiptAgreementStatus.DRAINING;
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

    public void moveTo(ManualReceiptAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual receipt agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((budget - interestRate) * 100.0) / 100.0;
    }

    public ManualReceiptAgreement copy() {
        return new ManualReceiptAgreement(
                code,
                label,
                glAccount,
                pinned,
                budget,
                title,
                locale,
                unit,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
