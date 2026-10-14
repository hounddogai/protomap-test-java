package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a manual accrual window and its current status. */
public final class ManualAccrualWindow {
    private String code;
    private String label;
    private final double ratio;
    private int endsAt;
    private final boolean pinned;
    private ManualAccrualWindowStatus status;

    public ManualAccrualWindow(
            String code,
            String label,
            double ratio,
            int endsAt,
            boolean pinned,
            ManualAccrualWindowStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.endsAt = endsAt;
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

    public double getRatio() {
        return ratio;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ManualAccrualWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ManualAccrualWindowStatus status) {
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

    public boolean canMoveTo(ManualAccrualWindowStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ManualAccrualWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual accrual window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "manual accrual window", code);
    }

    public double projectedVolume() {
        return Math.round(ratio * (double) endsAt * 100.0) / 100.0;
    }

    public ManualAccrualWindow copy() {
        return new ManualAccrualWindow(code, label, ratio, endsAt, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
