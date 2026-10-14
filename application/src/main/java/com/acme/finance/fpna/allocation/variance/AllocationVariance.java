package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.text.Text;

/** A allocation variance as the allocation team keeps it. */
public final class AllocationVariance {
    private String code;
    private final String name;
    private String locale;
    private String contactEmail;
    private final String label;
    private final String fiscalPeriod;
    private final boolean active;
    private final double approvalLimit;
    private final double minimum;
    private final int capacity;
    private final String counterparty;
    private AllocationVarianceStatus status;

    public AllocationVariance(
            String code,
            String name,
            String locale,
            String contactEmail,
            String label,
            String fiscalPeriod,
            boolean active,
            double approvalLimit,
            double minimum,
            int capacity,
            String counterparty,
            AllocationVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.contactEmail = contactEmail;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.active = active;
        this.approvalLimit = approvalLimit;
        this.minimum = minimum;
        this.capacity = capacity;
        this.counterparty = counterparty;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isActive() {
        return active;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public AllocationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationVarianceStatus status) {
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

    public boolean canMoveTo(AllocationVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AllocationVarianceStatus.GRANTED || next == AllocationVarianceStatus.REVOKED;
            }
            case GRANTED -> {
                return next == AllocationVarianceStatus.REVOKED || next == AllocationVarianceStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == AllocationVarianceStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AllocationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveLoad() {
        return Math.round((approvalLimit + minimum) * 100.0) / 100.0;
    }

    public AllocationVariance copy() {
        return new AllocationVariance(
                code,
                name,
                locale,
                contactEmail,
                label,
                fiscalPeriod,
                active,
                approvalLimit,
                minimum,
                capacity,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
