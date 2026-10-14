package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A right of use group. Its code is unique within a tenant. */
public final class RightOfUseGroup {
    private String code;
    private String label;
    private int createdAt;
    private final double budget;
    private final String glAccount;
    private final double taxRate;
    private final double ceiling;
    private final String currency;
    private final List<String> tags;
    private final String summary;
    private final String notes;
    private RightOfUseGroupStatus status;

    public RightOfUseGroup(
            String code,
            String label,
            int createdAt,
            double budget,
            String glAccount,
            double taxRate,
            double ceiling,
            String currency,
            List<String> tags,
            String summary,
            String notes,
            RightOfUseGroupStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.budget = budget;
        this.glAccount = glAccount;
        this.taxRate = taxRate;
        this.ceiling = ceiling;
        this.currency = currency;
        this.tags = tags;
        this.summary = summary;
        this.notes = notes;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getBudget() {
        return budget;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCurrency() {
        return currency;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getSummary() {
        return summary;
    }

    public String getNotes() {
        return notes;
    }

    public RightOfUseGroupStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RightOfUseGroupStatus.DRAINING || next == RightOfUseGroupStatus.STOPPED;
            }
            case READY -> {
                return next == RightOfUseGroupStatus.DRAINING;
            }
            case DRAINING -> {
                return next == RightOfUseGroupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netLoad() {
        return Math.round(budget * taxRate * 100.0) / 100.0;
    }

    public RightOfUseGroup copy() {
        return new RightOfUseGroup(
                code,
                label,
                createdAt,
                budget,
                glAccount,
                taxRate,
                ceiling,
                currency,
                tags,
                summary,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
