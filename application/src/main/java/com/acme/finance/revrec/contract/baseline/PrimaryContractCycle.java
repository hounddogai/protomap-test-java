package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.text.Text;

/** One primary contract cycle, with what the planners need to act on it. */
public final class PrimaryContractCycle {
    private final String code;
    private String title;
    private String name;
    private final double cost;
    private String currency;
    private final String phone;
    private final String counterparty;
    private final boolean archived;
    private int endsAt;
    private PrimaryContractCycleStatus status;

    public PrimaryContractCycle(
            String code,
            String title,
            String name,
            double cost,
            String currency,
            String phone,
            String counterparty,
            boolean archived,
            int endsAt,
            PrimaryContractCycleStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.cost = cost;
        this.currency = currency;
        this.phone = phone;
        this.counterparty = counterparty;
        this.archived = archived;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCost() {
        return cost;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getPhone() {
        return phone;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public PrimaryContractCycleStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryContractCycleStatus status) {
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

    public boolean canMoveTo(PrimaryContractCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PrimaryContractCycleStatus.PENDING;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PrimaryContractCycleStatus.SUSPENDED;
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

    public void moveTo(PrimaryContractCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary contract cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedValue() {
        return Math.round(((double) endsAt - cost) * 100.0) / 100.0;
    }

    public PrimaryContractCycle copy() {
        return new PrimaryContractCycle(
                code,
                title,
                name,
                cost,
                currency,
                phone,
                counterparty,
                archived,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
