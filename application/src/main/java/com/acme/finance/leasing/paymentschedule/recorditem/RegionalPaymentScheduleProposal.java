package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.text.Text;

/** A regional payment schedule proposal as the payment schedule team keeps it. */
public final class RegionalPaymentScheduleProposal {
    private String code;
    private final String name;
    private final String country;
    private final double budget;
    private final double margin;
    private final String category;
    private final String locale;
    private double floorValue;
    private final String summary;
    private final String title;
    private RegionalPaymentScheduleProposalStatus status;

    public RegionalPaymentScheduleProposal(
            String code,
            String name,
            String country,
            double budget,
            double margin,
            String category,
            String locale,
            double floorValue,
            String summary,
            String title,
            RegionalPaymentScheduleProposalStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.budget = budget;
        this.margin = margin;
        this.category = category;
        this.locale = locale;
        this.floorValue = floorValue;
        this.summary = summary;
        this.title = title;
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

    public String getCountry() {
        return country;
    }

    public double getBudget() {
        return budget;
    }

    public double getMargin() {
        return margin;
    }

    public String getCategory() {
        return category;
    }

    public String getLocale() {
        return locale;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getSummary() {
        return summary;
    }

    public String getTitle() {
        return title;
    }

    public RegionalPaymentScheduleProposalStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalPaymentScheduleProposalStatus status) {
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

    public boolean canMoveTo(RegionalPaymentScheduleProposalStatus next) {
        switch (status) {
            case NEW -> {
                return next == RegionalPaymentScheduleProposalStatus.RUNNING;
            }
            case QUEUED -> {
                return next == RegionalPaymentScheduleProposalStatus.RUNNING || next == RegionalPaymentScheduleProposalStatus.DONE;
            }
            case RUNNING -> {
                return next == RegionalPaymentScheduleProposalStatus.DONE;
            }
            case DONE -> {
                return next == RegionalPaymentScheduleProposalStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RegionalPaymentScheduleProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional payment schedule proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedVolume() {
        return Math.round(margin * budget * 100.0) / 100.0;
    }

    public RegionalPaymentScheduleProposal copy() {
        return new RegionalPaymentScheduleProposal(
                code,
                name,
                country,
                budget,
                margin,
                category,
                locale,
                floorValue,
                summary,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
