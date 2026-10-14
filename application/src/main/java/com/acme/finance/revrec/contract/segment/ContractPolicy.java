package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.text.Text;

/** A contract policy as the contract team keeps it. */
public final class ContractPolicy {
    private final String code;
    private final String name;
    private final String source;
    private final String currency;
    private final boolean active;
    private final double ratio;
    private final int graceDays;
    private final String summary;
    private final String locale;
    private final String counterparty;
    private final boolean approved;
    private ContractPolicyStatus status;

    public ContractPolicy(
            String code,
            String name,
            String source,
            String currency,
            boolean active,
            double ratio,
            int graceDays,
            String summary,
            String locale,
            String counterparty,
            boolean approved,
            ContractPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.currency = currency;
        this.active = active;
        this.ratio = ratio;
        this.graceDays = graceDays;
        this.summary = summary;
        this.locale = locale;
        this.counterparty = counterparty;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isActive() {
        return active;
    }

    public double getRatio() {
        return ratio;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSummary() {
        return summary;
    }

    public String getLocale() {
        return locale;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isApproved() {
        return approved;
    }

    public ContractPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ContractPolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ContractPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ContractPolicyStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ContractPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "contract policy", code);
    }

    public double weightedTotal() {
        return Math.round(((double) graceDays + ratio) * 100.0) / 100.0;
    }

    public ContractPolicy copy() {
        return new ContractPolicy(
                code,
                name,
                source,
                currency,
                active,
                ratio,
                graceDays,
                summary,
                locale,
                counterparty,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
