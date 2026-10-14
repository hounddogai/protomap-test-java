package com.acme.finance.closeops.reconciliation.audit;

import com.acme.finance.kit.text.Text;

/** A reconciliation preference. Its code is unique within a tenant. */
public final class ReconciliationPreference {
    private final String code;
    private String name;
    private final String title;
    private int graceDays;
    private String glAccount;
    private double amount;
    private final String channel;
    private final double discount;
    private final int quantity;
    private ReconciliationPreferenceStatus status;

    public ReconciliationPreference(
            String code,
            String name,
            String title,
            int graceDays,
            String glAccount,
            double amount,
            String channel,
            double discount,
            int quantity,
            ReconciliationPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.graceDays = graceDays;
        this.glAccount = glAccount;
        this.amount = amount;
        this.channel = channel;
        this.discount = discount;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getChannel() {
        return channel;
    }

    public double getDiscount() {
        return discount;
    }

    public int getQuantity() {
        return quantity;
    }

    public ReconciliationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationPreferenceStatus status) {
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

    public boolean canMoveTo(ReconciliationPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ReconciliationPreferenceStatus.RUNNING || next == ReconciliationPreferenceStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ReconciliationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "reconciliation preference", code);
    }

    public double weightedLoad() {
        return Math.round((double) quantity * amount * 100.0) / 100.0;
    }

    public ReconciliationPreference copy() {
        return new ReconciliationPreference(
                code,
                name,
                title,
                graceDays,
                glAccount,
                amount,
                channel,
                discount,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
