package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.text.Text;

/** A liquidity policy. Its code is unique within a tenant. */
public final class LiquidityPolicy {
    private String code;
    private final String name;
    private String locale;
    private String phone;
    private final String region;
    private int createdAt;
    private final String currency;
    private final double margin;
    private final int windowDays;
    private final int quantity;
    private final String glAccount;
    private LiquidityPolicyStatus status;

    public LiquidityPolicy(
            String code,
            String name,
            String locale,
            String phone,
            String region,
            int createdAt,
            String currency,
            double margin,
            int windowDays,
            int quantity,
            String glAccount,
            LiquidityPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.phone = phone;
        this.region = region;
        this.createdAt = createdAt;
        this.currency = currency;
        this.margin = margin;
        this.windowDays = windowDays;
        this.quantity = quantity;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRegion() {
        return region;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCurrency() {
        return currency;
    }

    public double getMargin() {
        return margin;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public LiquidityPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityPolicyStatus status) {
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

    public boolean canMoveTo(LiquidityPolicyStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LiquidityPolicyStatus.IN_PROGRESS || next == LiquidityPolicyStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LiquidityPolicyStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == LiquidityPolicyStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedValue() {
        return Math.round(((double) createdAt - (double) quantity) * 100.0) / 100.0;
    }

    public LiquidityPolicy copy() {
        return new LiquidityPolicy(
                code,
                name,
                locale,
                phone,
                region,
                createdAt,
                currency,
                margin,
                windowDays,
                quantity,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
