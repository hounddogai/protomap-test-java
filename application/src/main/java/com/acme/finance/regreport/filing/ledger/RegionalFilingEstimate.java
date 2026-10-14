package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.text.Text;

/** The record of a regional filing estimate and its current status. */
public final class RegionalFilingEstimate {
    private final String code;
    private final String label;
    private final boolean archived;
    private final String entityCode;
    private final double ceiling;
    private final String costCenter;
    private final String contactEmail;
    private final double cost;
    private final String counterparty;
    private RegionalFilingEstimateStatus status;

    public RegionalFilingEstimate(
            String code,
            String label,
            boolean archived,
            String entityCode,
            double ceiling,
            String costCenter,
            String contactEmail,
            double cost,
            String counterparty,
            RegionalFilingEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.entityCode = entityCode;
        this.ceiling = ceiling;
        this.costCenter = costCenter;
        this.contactEmail = contactEmail;
        this.cost = cost;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getCost() {
        return cost;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public RegionalFilingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalFilingEstimateStatus status) {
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

    public boolean canMoveTo(RegionalFilingEstimateStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RegionalFilingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional filing estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netLoad() {
        return Math.round((cost - ceiling) * 100.0) / 100.0;
    }

    public RegionalFilingEstimate copy() {
        return new RegionalFilingEstimate(
                code,
                label,
                archived,
                entityCode,
                ceiling,
                costCenter,
                contactEmail,
                cost,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
