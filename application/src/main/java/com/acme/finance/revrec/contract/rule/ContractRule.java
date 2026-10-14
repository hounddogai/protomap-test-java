package com.acme.finance.revrec.contract.rule;

import com.acme.finance.kit.text.Text;

/** One contract rule, with what the planners need to act on it. */
public final class ContractRule {
    private String code;
    private final String title;
    private int revision;
    private final String channel;
    private final double discount;
    private String entityCode;
    private double taxRate;
    private int capacity;
    private final String description;
    private final String category;
    private final double principal;
    private ContractRuleStatus status;

    public ContractRule(
            String code,
            String title,
            int revision,
            String channel,
            double discount,
            String entityCode,
            double taxRate,
            int capacity,
            String description,
            String category,
            double principal,
            ContractRuleStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.channel = channel;
        this.discount = discount;
        this.entityCode = entityCode;
        this.taxRate = taxRate;
        this.capacity = capacity;
        this.description = description;
        this.category = category;
        this.principal = principal;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getChannel() {
        return channel;
    }

    public double getDiscount() {
        return discount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public double getPrincipal() {
        return principal;
    }

    public ContractRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ContractRuleStatus status) {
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

    public boolean canMoveTo(ContractRuleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ContractRuleStatus.ACTIVE || next == ContractRuleStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ContractRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedExposure() {
        return Math.round(taxRate * discount * 100.0) / 100.0;
    }

    public ContractRule copy() {
        return new ContractRule(
                code,
                title,
                revision,
                channel,
                discount,
                entityCode,
                taxRate,
                capacity,
                description,
                category,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
