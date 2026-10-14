package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.text.Text;

/** One tiered contract cycle, with what the planners need to act on it. */
public final class TieredContractCycle {
    private final String code;
    private String label;
    private String externalRef;
    private final String description;
    private final boolean archived;
    private final String costCenter;
    private final String title;
    private double amount;
    private TieredContractCycleStatus status;

    public TieredContractCycle(
            String code,
            String label,
            String externalRef,
            String description,
            boolean archived,
            String costCenter,
            String title,
            double amount,
            TieredContractCycleStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.description = description;
        this.archived = archived;
        this.costCenter = costCenter;
        this.title = title;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getDescription() {
        return description;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public TieredContractCycleStatus getStatus() {
        return status;
    }

    public void setStatus(TieredContractCycleStatus status) {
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

    public boolean canMoveTo(TieredContractCycleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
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

    public void moveTo(TieredContractCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered contract cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return amount;
    }

    public TieredContractCycle copy() {
        return new TieredContractCycle(
                code,
                label,
                externalRef,
                description,
                archived,
                costCenter,
                title,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
