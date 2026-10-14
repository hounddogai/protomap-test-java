package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.text.Text;

/** A fund preference as the fund team keeps it. */
public final class FundPreference {
    private String code;
    private final String name;
    private final boolean approved;
    private final String locale;
    private String ledgerCode;
    private final double principal;
    private final String reviewer;
    private final boolean archived;
    private double budget;
    private FundPreferenceStatus status;

    public FundPreference(
            String code,
            String name,
            boolean approved,
            String locale,
            String ledgerCode,
            double principal,
            String reviewer,
            boolean archived,
            double budget,
            FundPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.locale = locale;
        this.ledgerCode = ledgerCode;
        this.principal = principal;
        this.reviewer = reviewer;
        this.archived = archived;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getLocale() {
        return locale;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public FundPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(FundPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundPreferenceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FundPreferenceStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FundPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedValue() {
        return Math.round(principal * budget * 100.0) / 100.0;
    }

    public FundPreference copy() {
        return new FundPreference(
                code,
                name,
                approved,
                locale,
                ledgerCode,
                principal,
                reviewer,
                archived,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
