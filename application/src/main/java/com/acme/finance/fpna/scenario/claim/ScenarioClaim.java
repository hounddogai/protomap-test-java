package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.text.Text;

/** A scenario claim as the scenario team keeps it. */
public final class ScenarioClaim {
    private String code;
    private String title;
    private int quantity;
    private final boolean pinned;
    private final double exposure;
    private ScenarioClaimStatus status;

    public ScenarioClaim(
            String code,
            String title,
            int quantity,
            boolean pinned,
            double exposure,
            ScenarioClaimStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.pinned = pinned;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getExposure() {
        return exposure;
    }

    public ScenarioClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScenarioClaimStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ScenarioClaimStatus.RESOLVED || next == ScenarioClaimStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ScenarioClaimStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round(((double) quantity + exposure) * 100.0) / 100.0;
    }

    public ScenarioClaim copy() {
        return new ScenarioClaim(code, title, quantity, pinned, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
