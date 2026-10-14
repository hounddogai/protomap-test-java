package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.text.Text;

/** One right of use score, with what the planners need to act on it. */
public final class RightOfUseScore {
    private final String code;
    private String name;
    private double amount;
    private final double discount;
    private String category;
    private final String ledgerCode;
    private final String label;
    private RightOfUseScoreStatus status;

    public RightOfUseScore(
            String code,
            String name,
            double amount,
            double discount,
            String category,
            String ledgerCode,
            String label,
            RightOfUseScoreStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.discount = discount;
        this.category = category;
        this.ledgerCode = ledgerCode;
        this.label = label;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getLabel() {
        return label;
    }

    public RightOfUseScoreStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseScoreStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double projectedValue() {
        return Math.round((amount - discount) * 100.0) / 100.0;
    }

    public RightOfUseScore copy() {
        return new RightOfUseScore(code, name, amount, discount, category, ledgerCode, label, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
