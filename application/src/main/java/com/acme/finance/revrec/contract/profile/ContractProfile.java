package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.text.Text;

/** A contract profile as the contract team keeps it. */
public final class ContractProfile {
    private final String code;
    private final String title;
    private double rate;
    private double principal;
    private final double interestRate;
    private final int priority;
    private final int graceDays;
    private final String description;
    private final double taxRate;
    private String checksum;
    private ContractProfileStatus status;

    public ContractProfile(
            String code,
            String title,
            double rate,
            double principal,
            double interestRate,
            int priority,
            int graceDays,
            String description,
            double taxRate,
            String checksum,
            ContractProfileStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.principal = principal;
        this.interestRate = interestRate;
        this.priority = priority;
        this.graceDays = graceDays;
        this.description = description;
        this.taxRate = taxRate;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getPriority() {
        return priority;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getDescription() {
        return description;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public ContractProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ContractProfileStatus status) {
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

    public boolean canMoveTo(ContractProfileStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ContractProfileStatus.GRANTED || next == ContractProfileStatus.REVOKED;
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
                return next == ContractProfileStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ContractProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedVolume() {
        return Math.round(rate * taxRate * 100.0) / 100.0;
    }

    public ContractProfile copy() {
        return new ContractProfile(
                code,
                title,
                rate,
                principal,
                interestRate,
                priority,
                graceDays,
                description,
                taxRate,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
