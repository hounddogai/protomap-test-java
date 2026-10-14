package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a nexus claim and its current status. */
public final class NexusClaim {
    private String code;
    private String label;
    private final String title;
    private String phone;
    private final String notes;
    private int createdAt;
    private final boolean visible;
    private final String unit;
    private double cost;
    private final int endsAt;
    private final boolean active;
    private NexusClaimStatus status;

    public NexusClaim(
            String code,
            String label,
            String title,
            String phone,
            String notes,
            int createdAt,
            boolean visible,
            String unit,
            double cost,
            int endsAt,
            boolean active,
            NexusClaimStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.phone = phone;
        this.notes = notes;
        this.createdAt = createdAt;
        this.visible = visible;
        this.unit = unit;
        this.cost = cost;
        this.endsAt = endsAt;
        this.active = active;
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

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getNotes() {
        return notes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getUnit() {
        return unit;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public boolean isActive() {
        return active;
    }

    public NexusClaimStatus getStatus() {
        return status;
    }

    public void setStatus(NexusClaimStatus status) {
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

    public boolean canMoveTo(NexusClaimStatus next) {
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
                return next == NexusClaimStatus.READY || next == NexusClaimStatus.DRAINING;
            }
            case READY -> {
                return next == NexusClaimStatus.DRAINING || next == NexusClaimStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NexusClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) createdAt + cost) * 100.0) / 100.0;
    }

    public NexusClaim copy() {
        return new NexusClaim(code, label, title, phone, notes, createdAt, visible, unit, cost, endsAt, active, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
