package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.text.Text;

/** A spend limit bundle as the spend limit team keeps it. */
public final class SpendLimitBundle {
    private String code;
    private String title;
    private final double interestRate;
    private final String contactEmail;
    private final String ledgerCode;
    private final String description;
    private final String category;
    private SpendLimitBundleStatus status;

    public SpendLimitBundle(
            String code,
            String title,
            double interestRate,
            String contactEmail,
            String ledgerCode,
            String description,
            String category,
            SpendLimitBundleStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.contactEmail = contactEmail;
        this.ledgerCode = ledgerCode;
        this.description = description;
        this.category = category;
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

    public double getInterestRate() {
        return interestRate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public SpendLimitBundleStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitBundleStatus status) {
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

    public boolean canMoveTo(SpendLimitBundleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SpendLimitBundleStatus.PENDING || next == SpendLimitBundleStatus.CLOSED;
            }
            case PENDING -> {
                return next == SpendLimitBundleStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == SpendLimitBundleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "spend limit bundle", code);
    }

    public double measuredValue() {
        return interestRate;
    }

    public SpendLimitBundle copy() {
        return new SpendLimitBundle(code, title, interestRate, contactEmail, ledgerCode, description, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
