package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One amortization summary, with what the planners need to act on it. */
public final class AmortizationSummary {
    private String code;
    private String label;
    private final boolean active;
    private final String category;
    private String glAccount;
    private final Map<String, String> attributes;
    private double amount;
    private int createdAt;
    private final String unit;
    private final boolean pinned;
    private AmortizationSummaryStatus status;

    public AmortizationSummary(
            String code,
            String label,
            boolean active,
            String category,
            String glAccount,
            Map<String, String> attributes,
            double amount,
            int createdAt,
            String unit,
            boolean pinned,
            AmortizationSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.category = category;
        this.glAccount = glAccount;
        this.attributes = attributes;
        this.amount = amount;
        this.createdAt = createdAt;
        this.unit = unit;
        this.pinned = pinned;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isActive() {
        return active;
    }

    public String getCategory() {
        return category;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public AmortizationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationSummaryStatus status) {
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

    public boolean canMoveTo(AmortizationSummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == AmortizationSummaryStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AmortizationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double netVolume() {
        return Math.round(amount * (double) createdAt * 100.0) / 100.0;
    }

    public AmortizationSummary copy() {
        return new AmortizationSummary(
                code,
                label,
                active,
                category,
                glAccount,
                attributes,
                amount,
                createdAt,
                unit,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
