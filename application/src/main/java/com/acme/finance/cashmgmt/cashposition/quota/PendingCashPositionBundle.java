package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One pending cash position bundle, with what the planners need to act on it. */
public final class PendingCashPositionBundle {
    private String code;
    private final String title;
    private double maximum;
    private final boolean approved;
    private double interestRate;
    private final int valueDate;
    private final boolean active;
    private int updatedAt;
    private final List<String> tags;
    private final double principal;
    private PendingCashPositionBundleStatus status;

    public PendingCashPositionBundle(
            String code,
            String title,
            double maximum,
            boolean approved,
            double interestRate,
            int valueDate,
            boolean active,
            int updatedAt,
            List<String> tags,
            double principal,
            PendingCashPositionBundleStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.approved = approved;
        this.interestRate = interestRate;
        this.valueDate = valueDate;
        this.active = active;
        this.updatedAt = updatedAt;
        this.tags = tags;
        this.principal = principal;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isActive() {
        return active;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getPrincipal() {
        return principal;
    }

    public PendingCashPositionBundleStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCashPositionBundleStatus status) {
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

    public boolean canMoveTo(PendingCashPositionBundleStatus next) {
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
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PendingCashPositionBundleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingCashPositionBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending cash position bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round(((double) updatedAt - interestRate) * 100.0) / 100.0;
    }

    public PendingCashPositionBundle copy() {
        return new PendingCashPositionBundle(
                code,
                title,
                maximum,
                approved,
                interestRate,
                valueDate,
                active,
                updatedAt,
                tags,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
