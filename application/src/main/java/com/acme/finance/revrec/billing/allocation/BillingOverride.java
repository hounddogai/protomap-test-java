package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A billing override as the billing team keeps it. */
public final class BillingOverride {
    private final String code;
    private final String name;
    private final int capacity;
    private final String invoiceRef;
    private final double maximum;
    private final List<String> tags;
    private final double weight;
    private final String description;
    private final String summary;
    private BillingOverrideStatus status;

    public BillingOverride(
            String code,
            String name,
            int capacity,
            String invoiceRef,
            double maximum,
            List<String> tags,
            double weight,
            String description,
            String summary,
            BillingOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.invoiceRef = invoiceRef;
        this.maximum = maximum;
        this.tags = tags;
        this.weight = weight;
        this.description = description;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getMaximum() {
        return maximum;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getWeight() {
        return weight;
    }

    public String getDescription() {
        return description;
    }

    public String getSummary() {
        return summary;
    }

    public BillingOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(BillingOverrideStatus status) {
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

    public boolean canMoveTo(BillingOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BillingOverrideStatus.GRANTED || next == BillingOverrideStatus.REVOKED;
            }
            case GRANTED -> {
                return next == BillingOverrideStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedTotal() {
        return Math.round((maximum - (double) capacity) * 100.0) / 100.0;
    }

    public BillingOverride copy() {
        return new BillingOverride(
                code,
                name,
                capacity,
                invoiceRef,
                maximum,
                tags,
                weight,
                description,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
