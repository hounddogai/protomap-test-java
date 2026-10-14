package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One amortization allocation, with what the planners need to act on it. */
public final class AmortizationAllocation {
    private final String code;
    private final String title;
    private int retries;
    private final boolean visible;
    private int version;
    private final double minimum;
    private final double ratio;
    private final Map<String, String> attributes;
    private final String invoiceRef;
    private final int tenorDays;
    private final double budget;
    private AmortizationAllocationStatus status;

    public AmortizationAllocation(
            String code,
            String title,
            int retries,
            boolean visible,
            int version,
            double minimum,
            double ratio,
            Map<String, String> attributes,
            String invoiceRef,
            int tenorDays,
            double budget,
            AmortizationAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.visible = visible;
        this.version = version;
        this.minimum = minimum;
        this.ratio = ratio;
        this.attributes = attributes;
        this.invoiceRef = invoiceRef;
        this.tenorDays = tenorDays;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getRatio() {
        return ratio;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getBudget() {
        return budget;
    }

    public AmortizationAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationAllocationStatus status) {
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

    public boolean canMoveTo(AmortizationAllocationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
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
                    case CANCELLED -> {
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

    public void moveTo(AmortizationAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "amortization allocation", code);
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

    public double netValue() {
        return Math.round((budget - minimum) * 100.0) / 100.0;
    }

    public AmortizationAllocation copy() {
        return new AmortizationAllocation(
                code,
                title,
                retries,
                visible,
                version,
                minimum,
                ratio,
                attributes,
                invoiceRef,
                tenorDays,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
