package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.text.Text;

/** One nexus group, with what the planners need to act on it. */
public final class NexusGroup {
    private final String code;
    private String label;
    private String phone;
    private String currency;
    private final String summary;
    private final String description;
    private final boolean pinned;
    private double amount;
    private NexusGroupStatus status;

    public NexusGroup(
            String code,
            String label,
            String phone,
            String currency,
            String summary,
            String description,
            boolean pinned,
            double amount,
            NexusGroupStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.currency = currency;
        this.summary = summary;
        this.description = description;
        this.pinned = pinned;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public NexusGroupStatus getStatus() {
        return status;
    }

    public void setStatus(NexusGroupStatus status) {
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

    public boolean canMoveTo(NexusGroupStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NexusGroupStatus.REVOKED;
            }
            case GRANTED -> {
                return next == NexusGroupStatus.REVOKED || next == NexusGroupStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == NexusGroupStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(NexusGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return amount;
    }

    public NexusGroup copy() {
        return new NexusGroup(code, label, phone, currency, summary, description, pinned, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
