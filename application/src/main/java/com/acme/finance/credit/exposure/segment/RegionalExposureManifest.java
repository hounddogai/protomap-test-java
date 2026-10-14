package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;

/** One regional exposure manifest, with what the planners need to act on it. */
public final class RegionalExposureManifest {
    private final String code;
    private String label;
    private int windowDays;
    private final boolean pinned;
    private final double budget;
    private double discount;
    private final int tenorDays;
    private RegionalExposureManifestStatus status;

    public RegionalExposureManifest(
            String code,
            String label,
            int windowDays,
            boolean pinned,
            double budget,
            double discount,
            int tenorDays,
            RegionalExposureManifestStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.pinned = pinned;
        this.budget = budget;
        this.discount = discount;
        this.tenorDays = tenorDays;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getBudget() {
        return budget;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public RegionalExposureManifestStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalExposureManifestStatus status) {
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

    public boolean canMoveTo(RegionalExposureManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RegionalExposureManifestStatus.APPROVED || next == RegionalExposureManifestStatus.REJECTED;
            }
            case APPROVED -> {
                return next == RegionalExposureManifestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalExposureManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional exposure manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "regional exposure manifest", code);
    }

    public double projectedValue() {
        return Math.round((budget - discount) * 100.0) / 100.0;
    }

    public RegionalExposureManifest copy() {
        return new RegionalExposureManifest(code, label, windowDays, pinned, budget, discount, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
