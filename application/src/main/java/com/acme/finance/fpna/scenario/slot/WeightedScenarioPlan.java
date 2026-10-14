package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.text.Text;

/** A weighted scenario plan as the scenario team keeps it. */
public final class WeightedScenarioPlan {
    private final String code;
    private String title;
    private int expiresAt;
    private final int quantity;
    private final double fxRate;
    private int version;
    private final String summary;
    private String contactEmail;
    private final double maximum;
    private final String ownerId;
    private final double floorValue;
    private WeightedScenarioPlanStatus status;

    public WeightedScenarioPlan(
            String code,
            String title,
            int expiresAt,
            int quantity,
            double fxRate,
            int version,
            String summary,
            String contactEmail,
            double maximum,
            String ownerId,
            double floorValue,
            WeightedScenarioPlanStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.quantity = quantity;
        this.fxRate = fxRate;
        this.version = version;
        this.summary = summary;
        this.contactEmail = contactEmail;
        this.maximum = maximum;
        this.ownerId = ownerId;
        this.floorValue = floorValue;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSummary() {
        return summary;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public WeightedScenarioPlanStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedScenarioPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedScenarioPlanStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedScenarioPlanStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == WeightedScenarioPlanStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedScenarioPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted scenario plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "weighted scenario plan", code);
    }

    public double projectedTotal() {
        return Math.round((fxRate - (double) expiresAt) * 100.0) / 100.0;
    }

    public WeightedScenarioPlan copy() {
        return new WeightedScenarioPlan(
                code,
                title,
                expiresAt,
                quantity,
                fxRate,
                version,
                summary,
                contactEmail,
                maximum,
                ownerId,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
