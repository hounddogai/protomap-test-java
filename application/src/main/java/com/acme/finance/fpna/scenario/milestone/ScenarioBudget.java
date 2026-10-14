package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A scenario budget as the scenario team keeps it. */
public final class ScenarioBudget {
    private String code;
    private final String label;
    private String description;
    private double taxRate;
    private String invoiceRef;
    private final String entityCode;
    private final double floorValue;
    private final double approvalLimit;
    private final List<String> tags;
    private final String country;
    private ScenarioBudgetStatus status;

    public ScenarioBudget(
            String code,
            String label,
            String description,
            double taxRate,
            String invoiceRef,
            String entityCode,
            double floorValue,
            double approvalLimit,
            List<String> tags,
            String country,
            ScenarioBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.taxRate = taxRate;
        this.invoiceRef = invoiceRef;
        this.entityCode = entityCode;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.tags = tags;
        this.country = country;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCountry() {
        return country;
    }

    public ScenarioBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioBudgetStatus status) {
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

    public boolean canMoveTo(ScenarioBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScenarioBudgetStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ScenarioBudgetStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ScenarioBudgetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedExposure() {
        return Math.round(floorValue * approvalLimit * 100.0) / 100.0;
    }

    public ScenarioBudget copy() {
        return new ScenarioBudget(
                code,
                label,
                description,
                taxRate,
                invoiceRef,
                entityCode,
                floorValue,
                approvalLimit,
                tags,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
