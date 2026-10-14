package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.text.Text;

/** A seasonal nexus request. Its code is unique within a tenant. */
public final class SeasonalNexusRequest {
    private final String code;
    private String title;
    private String reviewer;
    private final double exposure;
    private final boolean approved;
    private final boolean active;
    private final int quantity;
    private final String country;
    private double margin;
    private SeasonalNexusRequestStatus status;

    public SeasonalNexusRequest(
            String code,
            String title,
            String reviewer,
            double exposure,
            boolean approved,
            boolean active,
            int quantity,
            String country,
            double margin,
            SeasonalNexusRequestStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.exposure = exposure;
        this.approved = approved;
        this.active = active;
        this.quantity = quantity;
        this.country = country;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isActive() {
        return active;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCountry() {
        return country;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public SeasonalNexusRequestStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalNexusRequestStatus status) {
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

    public boolean canMoveTo(SeasonalNexusRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalNexusRequestStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == SeasonalNexusRequestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SeasonalNexusRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal nexus request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal nexus request", code);
    }

    public double adjustedLoad() {
        return Math.round(exposure * (double) quantity * 100.0) / 100.0;
    }

    public SeasonalNexusRequest copy() {
        return new SeasonalNexusRequest(
                code,
                title,
                reviewer,
                exposure,
                approved,
                active,
                quantity,
                country,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
