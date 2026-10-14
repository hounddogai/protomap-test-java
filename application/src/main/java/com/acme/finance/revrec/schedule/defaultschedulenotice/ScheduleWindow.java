package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.text.Text;

/** A schedule window as the schedule team keeps it. */
public final class ScheduleWindow {
    private String code;
    private String title;
    private final double interestRate;
    private double discount;
    private String name;
    private int startsAt;
    private double weight;
    private final String fiscalPeriod;
    private final int sequence;
    private ScheduleWindowStatus status;

    public ScheduleWindow(
            String code,
            String title,
            double interestRate,
            double discount,
            String name,
            int startsAt,
            double weight,
            String fiscalPeriod,
            int sequence,
            ScheduleWindowStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.discount = discount;
        this.name = name;
        this.startsAt = startsAt;
        this.weight = weight;
        this.fiscalPeriod = fiscalPeriod;
        this.sequence = sequence;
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

    public double getInterestRate() {
        return interestRate;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getSequence() {
        return sequence;
    }

    public ScheduleWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleWindowStatus status) {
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

    public boolean canMoveTo(ScheduleWindowStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduleWindowStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduleWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedVolume() {
        return Math.round(((double) startsAt + weight) * 100.0) / 100.0;
    }

    public ScheduleWindow copy() {
        return new ScheduleWindow(
                code,
                title,
                interestRate,
                discount,
                name,
                startsAt,
                weight,
                fiscalPeriod,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
