package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a contract score and its current status. */
public final class ContractScore {
    private String code;
    private final String name;
    private final double fxRate;
    private final double interestRate;
    private final double amount;
    private String category;
    private String phone;
    private final String contactEmail;
    private final String glAccount;
    private double score;
    private final double rate;
    private ContractScoreStatus status;

    public ContractScore(
            String code,
            String name,
            double fxRate,
            double interestRate,
            double amount,
            String category,
            String phone,
            String contactEmail,
            String glAccount,
            double score,
            double rate,
            ContractScoreStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.interestRate = interestRate;
        this.amount = amount;
        this.category = category;
        this.phone = phone;
        this.contactEmail = contactEmail;
        this.glAccount = glAccount;
        this.score = score;
        this.rate = rate;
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

    public double getFxRate() {
        return fxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getRate() {
        return rate;
    }

    public ContractScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ContractScoreStatus status) {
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

    public boolean canMoveTo(ContractScoreStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ContractScoreStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ContractScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedValue() {
        return Math.round((interestRate - amount) * 100.0) / 100.0;
    }

    public ContractScore copy() {
        return new ContractScore(
                code,
                name,
                fxRate,
                interestRate,
                amount,
                category,
                phone,
                contactEmail,
                glAccount,
                score,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
