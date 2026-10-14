package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedContractForecastDurationMinutesRangeRule(int min, int max) implements BatchedContractForecastRule {
    @Override
    public List<String> check(BatchedContractForecast item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
