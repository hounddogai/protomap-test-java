package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.text.Text;

/** One fund rule, with what the planners need to act on it. */
public final class FundRule {
    private final String code;
    private String name;
    private final int graceDays;
    private final double weight;
    private final String costCenter;
    private final String ownerId;
    private final String contactEmail;
    private final String unit;
    private final String locale;
    private final String invoiceRef;
    private int limit;
    private FundRuleStatus status;

    public FundRule(
            String code,
            String name,
            int graceDays,
            double weight,
            String costCenter,
            String ownerId,
            String contactEmail,
            String unit,
            String locale,
            String invoiceRef,
            int limit,
            FundRuleStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.weight = weight;
        this.costCenter = costCenter;
        this.ownerId = ownerId;
        this.contactEmail = contactEmail;
        this.unit = unit;
        this.locale = locale;
        this.invoiceRef = invoiceRef;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getWeight() {
        return weight;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getUnit() {
        return unit;
    }

    public String getLocale() {
        return locale;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public FundRuleStatus getStatus() {
        return status;
    }

    public void setStatus(FundRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FundRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedLoad() {
        return Math.round(weight * (double) graceDays * 100.0) / 100.0;
    }

    public FundRule copy() {
        return new FundRule(
                code,
                name,
                graceDays,
                weight,
                costCenter,
                ownerId,
                contactEmail,
                unit,
                locale,
                invoiceRef,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
