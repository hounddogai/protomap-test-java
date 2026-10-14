package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A elimination target. Its code is unique within a tenant. */
public final class EliminationTarget {
    private final String code;
    private final String label;
    private int expiresAt;
    private final String country;
    private final String notes;
    private final String checksum;
    private final int quantity;
    private final List<String> tags;
    private final int durationMinutes;
    private final double taxRate;
    private final boolean pinned;
    private EliminationTargetStatus status;

    public EliminationTarget(
            String code,
            String label,
            int expiresAt,
            String country,
            String notes,
            String checksum,
            int quantity,
            List<String> tags,
            int durationMinutes,
            double taxRate,
            boolean pinned,
            EliminationTargetStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.country = country;
        this.notes = notes;
        this.checksum = checksum;
        this.quantity = quantity;
        this.tags = tags;
        this.durationMinutes = durationMinutes;
        this.taxRate = taxRate;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCountry() {
        return country;
    }

    public String getNotes() {
        return notes;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getQuantity() {
        return quantity;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public EliminationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(EliminationTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == EliminationTargetStatus.APPROVED;
            }
            case APPROVED -> {
                return next == EliminationTargetStatus.REJECTED || next == EliminationTargetStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == EliminationTargetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(EliminationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netTotal() {
        return Math.round(((double) quantity + (double) expiresAt) * 100.0) / 100.0;
    }

    public EliminationTarget copy() {
        return new EliminationTarget(
                code,
                label,
                expiresAt,
                country,
                notes,
                checksum,
                quantity,
                tags,
                durationMinutes,
                taxRate,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
