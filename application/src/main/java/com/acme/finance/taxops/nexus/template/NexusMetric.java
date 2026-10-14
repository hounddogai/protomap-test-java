package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.text.Text;

/** One nexus metric, with what the planners need to act on it. */
public final class NexusMetric {
    private String code;
    private final String label;
    private String glAccount;
    private String description;
    private final String name;
    private final boolean pinned;
    private final double amount;
    private NexusMetricStatus status;

    public NexusMetric(
            String code,
            String label,
            String glAccount,
            String description,
            String name,
            boolean pinned,
            double amount,
            NexusMetricStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.description = description;
        this.name = name;
        this.pinned = pinned;
        this.amount = amount;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getAmount() {
        return amount;
    }

    public NexusMetricStatus getStatus() {
        return status;
    }

    public void setStatus(NexusMetricStatus status) {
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

    public boolean canMoveTo(NexusMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == NexusMetricStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(NexusMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return amount;
    }

    public NexusMetric copy() {
        return new NexusMetric(code, label, glAccount, description, name, pinned, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
