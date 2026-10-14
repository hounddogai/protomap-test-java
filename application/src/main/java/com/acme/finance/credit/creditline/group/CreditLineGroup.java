package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A credit line group. Its code is unique within a tenant. */
public final class CreditLineGroup {
    private final String code;
    private final String name;
    private final String ownerId;
    private final double maximum;
    private final boolean pinned;
    private final double taxRate;
    private final Map<String, String> attributes;
    private final String timezone;
    private final double ceiling;
    private final String description;
    private final String invoiceRef;
    private CreditLineGroupStatus status;

    public CreditLineGroup(
            String code,
            String name,
            String ownerId,
            double maximum,
            boolean pinned,
            double taxRate,
            Map<String, String> attributes,
            String timezone,
            double ceiling,
            String description,
            String invoiceRef,
            CreditLineGroupStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.maximum = maximum;
        this.pinned = pinned;
        this.taxRate = taxRate;
        this.attributes = attributes;
        this.timezone = timezone;
        this.ceiling = ceiling;
        this.description = description;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getDescription() {
        return description;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public CreditLineGroupStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineGroupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CreditLineGroupStatus.VALIDATED || next == CreditLineGroupStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CreditLineGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedTotal() {
        return Math.round(ceiling * maximum * 100.0) / 100.0;
    }

    public CreditLineGroup copy() {
        return new CreditLineGroup(
                code,
                name,
                ownerId,
                maximum,
                pinned,
                taxRate,
                attributes,
                timezone,
                ceiling,
                description,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
