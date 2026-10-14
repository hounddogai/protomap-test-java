package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.text.Text;

/** A tiered statutory return variance as the statutory return team keeps it. */
public final class TieredStatutoryReturnVariance {
    private String code;
    private String title;
    private final boolean visible;
    private int expiresAt;
    private final String category;
    private TieredStatutoryReturnVarianceStatus status;

    public TieredStatutoryReturnVariance(
            String code,
            String title,
            boolean visible,
            int expiresAt,
            String category,
            TieredStatutoryReturnVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.expiresAt = expiresAt;
        this.category = category;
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

    public boolean isVisible() {
        return visible;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCategory() {
        return category;
    }

    public TieredStatutoryReturnVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(TieredStatutoryReturnVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredStatutoryReturnVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == TieredStatutoryReturnVarianceStatus.COMPLETED || next == TieredStatutoryReturnVarianceStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredStatutoryReturnVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered statutory return variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public TieredStatutoryReturnVariance copy() {
        return new TieredStatutoryReturnVariance(code, title, visible, expiresAt, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
