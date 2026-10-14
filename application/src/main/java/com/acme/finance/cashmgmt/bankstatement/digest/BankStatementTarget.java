package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a bank statement target and its current status. */
public final class BankStatementTarget {
    private final String code;
    private String name;
    private double score;
    private String country;
    private final double cost;
    private final List<String> tags;
    private String fiscalPeriod;
    private final int tenorDays;
    private final int valueDate;
    private final int quantity;
    private final double ratio;
    private BankStatementTargetStatus status;

    public BankStatementTarget(
            String code,
            String name,
            double score,
            String country,
            double cost,
            List<String> tags,
            String fiscalPeriod,
            int tenorDays,
            int valueDate,
            int quantity,
            double ratio,
            BankStatementTargetStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.country = country;
        this.cost = cost;
        this.tags = tags;
        this.fiscalPeriod = fiscalPeriod;
        this.tenorDays = tenorDays;
        this.valueDate = valueDate;
        this.quantity = quantity;
        this.ratio = ratio;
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

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getCost() {
        return cost;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getRatio() {
        return ratio;
    }

    public BankStatementTargetStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementTargetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == BankStatementTargetStatus.PUBLISHED || next == BankStatementTargetStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == BankStatementTargetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netLoad() {
        return Math.round(score * (double) tenorDays * 100.0) / 100.0;
    }

    public BankStatementTarget copy() {
        return new BankStatementTarget(
                code,
                name,
                score,
                country,
                cost,
                tags,
                fiscalPeriod,
                tenorDays,
                valueDate,
                quantity,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
